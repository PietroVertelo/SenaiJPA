package br.com.senaimg.sistema.JPA_Exemplo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class meuprojeto {

        public static void main(String[] args) {

            // O nome aqui precisa ser IGUAL ao "name" da persistence-unit no persistence.xml
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("SistemaDeGerenciamentoDeMusicaSpring");
            EntityManager em = emf.createEntityManager();

            EntityTransaction transaction = em.getTransaction();

            try {
                transaction.begin();


                // Cria um novo aluno
                Aluno aluno = new Aluno("Maria Silva", "maria.silva@email.com", "2005-03-15");

                // Salva no banco (o Hibernate cria a tabela automaticamente com update)
                em.persist(aluno);

                transaction.commit();

                System.out.println("Aluno salvo com sucesso! ID gerado: " + aluno.getId());

            } catch (Exception e) {
                transaction.rollback();
                e.printStackTrace();
            } finally {
                em.close();
                emf.close();
            }
        }
    }



