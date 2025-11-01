package com.example.repositivapdm;

import java.io.Serializable;
import java.util.Objects;

public class Fact implements Serializable {
    private String id;
    private String title;
    private String fact;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFact() {
        return fact;
    }

    public void setFact(String fact) {
        this.fact = fact;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Fact fact = (Fact) o;
        return Objects.equals(id, fact.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
