package org.example;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

public class ReflexaoAnalyzer {

    public void listarAtributos(Object objeto) {
        if (objeto == null) {
            System.out.println("Objeto é nulo");
            return;
        }

        System.out.println("=== ATRIBUTOS da classe " + objeto.getClass().getSimpleName() + " ===");
        List<Field> todosAtributos = obterTodosAtributos(objeto.getClass());
        
        for (Field atributo : todosAtributos) {
            exibirInformacaoAtributo(atributo);
        }
    }

    public void listarMetodos(Object objeto) {
        if (objeto == null) {
            System.out.println("Objeto é nulo");
            return;
        }

        System.out.println("=== MÉTODOS da classe " + objeto.getClass().getSimpleName() + " ===");
        List<Method> todosMetodos = obterTodosMetodos(objeto.getClass());
        
        for (Method metodo : todosMetodos) {
            exibirInformacaoMetodo(metodo);
        }
    }

    public void analisarCompleto(Object objeto) {
        listarAtributos(objeto);
        System.out.println();
        listarMetodos(objeto);
    }

    private List<Field> obterTodosAtributos(Class<?> clazz) {
        List<Field> atributos = new ArrayList<>();
        
        while (clazz != null && clazz != Object.class) {
            Field[] atributosDeclared = clazz.getDeclaredFields();
            for (Field atributo : atributosDeclared) {
                atributos.add(atributo);
            }
            clazz = clazz.getSuperclass();
        }
        
        return atributos;
    }

    private List<Method> obterTodosMetodos(Class<?> clazz) {
        List<Method> metodos = new ArrayList<>();
        
        while (clazz != null && clazz != Object.class) {
            Method[] metodosDeclared = clazz.getDeclaredMethods();
            for (Method metodo : metodosDeclared) {
                metodos.add(metodo);
            }
            clazz = clazz.getSuperclass();
        }
        
        return metodos;
    }

    private void exibirInformacaoAtributo(Field atributo) {
        String modificador = obterModificadores(atributo.getModifiers());
        String tipo = atributo.getType().getSimpleName();
        String nome = atributo.getName();
        String classeDeclaracao = atributo.getDeclaringClass().getSimpleName();
        
        System.out.printf("  %s %s %s (declarado em %s)%n", 
                         modificador, tipo, nome, classeDeclaracao);
    }

    private void exibirInformacaoMetodo(Method metodo) {
        String modificador = obterModificadores(metodo.getModifiers());
        String tipoRetorno = metodo.getReturnType().getSimpleName();
        String nome = metodo.getName();
        String parametros = obterParametros(metodo);
        String classeDeclaracao = metodo.getDeclaringClass().getSimpleName();
        
        System.out.printf("  %s %s %s(%s) (declarado em %s)%n", 
                         modificador, tipoRetorno, nome, parametros, classeDeclaracao);
    }

    private String obterModificadores(int modifiers) {
        StringBuilder sb = new StringBuilder();
        
        if (Modifier.isPublic(modifiers)) sb.append("public ");
        if (Modifier.isPrivate(modifiers)) sb.append("private ");
        if (Modifier.isProtected(modifiers)) sb.append("protected ");
        if (Modifier.isStatic(modifiers)) sb.append("static ");
        if (Modifier.isFinal(modifiers)) sb.append("final ");
        if (Modifier.isAbstract(modifiers)) sb.append("abstract ");
        
        return sb.toString().trim();
    }

    private String obterParametros(Method metodo) {
        Class<?>[] tiposParametros = metodo.getParameterTypes();
        if (tiposParametros.length == 0) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tiposParametros.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(tiposParametros[i].getSimpleName());
        }
        
        return sb.toString();
    }
}
