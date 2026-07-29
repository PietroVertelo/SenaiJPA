package br.com.senaimg.sistema.JPA_Exemplo;


import jakarta.persistence.*;

    @Entity
    @Table(name = "aluno")
    public class Aluno {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, length = 100)
        private String nome;

        @Column(nullable = false, unique = true)
        private String email;

        @Column(name = "data_nascimento")
        private String dataNascimento;

        // Construtor vazio (obrigatório pelo JPA)
        public Aluno() {
        }

        public Aluno(String nome, String email, String dataNascimento) {
            this.nome = nome;
            this.email = email;
            this.dataNascimento = dataNascimento;
        }

        // Getters e Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getDataNascimento() {
            return dataNascimento;
        }

        public void setDataNascimento(String dataNascimento) {
            this.dataNascimento = dataNascimento;
        }

        @Override
        public String toString() {
            return "Aluno{" +
                    "id=" + id +
                    ", nome='" + nome + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }
    }

