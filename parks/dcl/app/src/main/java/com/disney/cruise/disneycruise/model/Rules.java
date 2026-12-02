package com.disney.cruise.disneycruise.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class Rules implements Serializable {
    private List<String> categories;
    private List<String> elements;
    private List<String> types;

    public List<String> getCategories() {
        return this.categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public List<String> getTypes() {
        return this.types;
    }

    public void setTypes(List<String> types) {
        this.types = types;
    }

    public List<String> getElements() {
        return this.elements;
    }

    public void setElements(List<String> elements) {
        this.elements = elements;
    }

    public String toString() {
        return String.format("Rules [categories = %s, types = %s, elements = %s]", this.categories, this.types, this.elements);
    }
}
