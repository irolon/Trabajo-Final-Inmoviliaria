package com.inmobiliaria.inmobiliaria.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "propiedad")
public class Propiedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 150, message = "La dirección puede tener hasta 150 caracteres")
    @Column(nullable = false, length = 150)
    private String direccion;

    @NotNull(message = "Elegí el tipo de propiedad")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoPropiedad tipo;

    @NotNull(message = "Elegí venta o alquiler")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Operacion operacion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio tiene que ser mayor a 0")
    @Digits(integer = 13, fraction = 2, message = "El precio puede tener hasta 13 cifras y 2 decimales")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal precio;

    @NotNull(message = "Elegí la moneda")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private Moneda moneda;

    @Min(value = 1, message = "Tiene que tener al menos 1 ambiente")
    private Integer ambientes;

    @Positive(message = "Los metros cuadrados tienen que ser mayores a 0")
    private Integer metrosCuadrados;

    @Size(max = 2000, message = "La descripción puede tener hasta 2000 caracteres")
    @Column(length = 2000)
    private String descripcion;

    @Column(nullable = false)
    private boolean disponible = true;

    private String foto;

    public Propiedad() {
    }

    public Propiedad(String direccion, TipoPropiedad tipo, Operacion operacion, BigDecimal precio,
                     Moneda moneda, Integer ambientes, Integer metrosCuadrados, String descripcion) {
        this.direccion = direccion;
        this.tipo = tipo;
        this.operacion = operacion;
        this.precio = precio;
        this.moneda = moneda;
        this.ambientes = ambientes;
        this.metrosCuadrados = metrosCuadrados;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public TipoPropiedad getTipo() {
        return tipo;
    }

    public void setTipo(TipoPropiedad tipo) {
        this.tipo = tipo;
    }

    public Operacion getOperacion() {
        return operacion;
    }

    public void setOperacion(Operacion operacion) {
        this.operacion = operacion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

    public Integer getAmbientes() {
        return ambientes;
    }

    public void setAmbientes(Integer ambientes) {
        this.ambientes = ambientes;
    }

    public Integer getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public void setMetrosCuadrados(Integer metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}