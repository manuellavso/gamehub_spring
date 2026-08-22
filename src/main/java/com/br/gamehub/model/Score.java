package com.br.gamehub.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@JsonPropertyOrder({ "id", "game", "score", "usuario" })


@Entity
@Table(name = "tb_scores")
public class Score {

	@Id //PRIMARY KEY
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O atributo game é obrigatório!")
	@Column(length = 255)
	private String game;
	
	@NotNull(message = "O atributo score é obrigatório!")
	@Min(value = 0, message="O atributo score não pode ser negativo.")
	private Long score;
	
	//OBJETO DA CLASSE USUARIO
	@ManyToOne //FOREIGN KEY
	@JsonIgnoreProperties("score") //PARA NÃO TER UM LOOP
	@JoinColumn(name = "usuario_id", nullable = false)
	private Usuario usuario;

	
	//GETTERS AND SETTERS
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}

	public String getGame() {
		return game;
	}
	public void setGame(String game) {
		this.game = game;
	}

	public Long getScore() {
		return score;
	}
	public void setScore(Long score) {
		this.score = score;
	}

	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
					
			
}
