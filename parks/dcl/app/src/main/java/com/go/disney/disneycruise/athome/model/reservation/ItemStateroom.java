package com.go.disney.disneycruise.athome.model.reservation;

import com.braze.models.FeatureFlag;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ItemStateroom implements Serializable {

    @SerializedName("cabinCategory")
    private String cabinCategory;

    @SerializedName("deck")
    private String deck;

    @SerializedName("location")
    private String location;

    @SerializedName("media")
    private Media media;

    @SerializedName("medias")
    private Medias medias;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("name")
    private String name;

    @SerializedName(FeatureFlag.PROPERTIES_TYPE_NUMBER)
    private String number;

    public void setCabinCategory(String cabinCategory) {
        this.cabinCategory = cabinCategory;
    }

    public String getCabinCategory() {
        return this.cabinCategory;
    }

    public void setDeck(String deck) {
        this.deck = deck;
    }

    public String getDeck() {
        return this.deck;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return this.location;
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNumber() {
        String str = this.number;
        return str != null ? str : "";
    }

    public Media getMedia() {
        Media media = this.media;
        return media != null ? media : new Media();
    }

    public void setMedia(Media media) {
        this.media = media;
    }

    public Medias getMedias() {
        Medias medias = this.medias;
        return medias != null ? medias : new Medias();
    }

    public void setMedias(Medias medias) {
        this.medias = medias;
    }
}
