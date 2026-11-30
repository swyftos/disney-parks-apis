package com.disney.cruise.disneycruise.db.entities;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ContentImage implements Serializable {
    private HeroImage hero;
    private Thumbnail thumbnail;

    public Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(Thumbnail thumbnail) {
        this.thumbnail = thumbnail;
    }

    public HeroImage getHero() {
        return this.hero;
    }

    public void setHero(HeroImage hero) {
        this.hero = hero;
    }
}
