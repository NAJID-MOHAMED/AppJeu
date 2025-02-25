package com.model;


public class User {
	    private String nom;
	    private String email;
	    private String password;
	    private int bestScore;

    public User(String nom, String email, String password) {
        this.nom = nom;
        this.email = email;
        this.password = password;
    }

    public User(String nom, String email, String password, int bestScore) {
			super();
			this.nom = nom;
			this.email = email;
			this.password = password;
			this.bestScore = bestScore;
		}
		public String getNom() {
			return nom;
		}
		public String getEmail() {
			return email;
		}
		public String getPassword() {
			return password;
		}
		public int getBestScore() {
			return bestScore;
		}
		@Override
		public String toString() {
			return "User [nom=" + nom + ", email=" + email + ", password=" + password + ", bestScore=" + bestScore
					+ "]";
		}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setBestScore(int bestScore) {
		this.bestScore = bestScore;
	}
}
