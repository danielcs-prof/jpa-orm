package org;

import org.dao.ProfessorDAO;
import org.model.Professor;
import org.utils.HibernateUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ProfessorDAO dao = new ProfessorDAO();

        System.out.println("------[ Create Professor ] -------");
        Professor professor = new Professor();
        professor.setNome("DANIEL C. SILVA");
        professor.setMatricula("17317");
        professor.setTitulacao("Mestre");
        dao.salarProfessor(professor);

        System.out.println("");
        System.out.println("------[ Buscar por ID do Professor ] -------");
        Professor professorAux = dao.buscarProfessorPorId(1L);
        System.out.println(professorAux);

        System.out.println("");
        System.out.println("------[ Update Professor ] -------");
        if (professorAux != null) {
            professor.setMatricula("17317");
            professor.setTitulacao("Especialista");
            professor.setNome("Miguel C. SILVA");
            System.out.printf("Professor atualizado: " + dao.buscarProfessorPorId(1L));
        }

        System.out.println("");
        System.out.println("------[ Listar todos Professores ] -------");
        dao.buscarProfessores().forEach(System.out::println);

        System.out.println("");
        System.out.println("------[ Deletar Professor ] -------");
        if (dao.buscarProfessorPorId(1L) != null) {
            dao.deletarProfessor(1L);
        }
        HibernateUtil.shutdown();
    }
}