package com.go.disney.disneycruise.articles.ui.vo;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ArticleItem implements Serializable {
    private boolean aboutThisApp;
    private String contents;
    private int listIndex;
    private int listSize;
    private boolean magicBand;
    private boolean oneTrust;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContents() {
        return this.contents;
    }

    public void setContents(String str) {
        this.contents = str;
    }

    public boolean isAboutThisApp() {
        return this.aboutThisApp;
    }

    public void setAboutThisApp(boolean z) {
        this.aboutThisApp = z;
    }

    public boolean isMagicBand() {
        return this.magicBand;
    }

    public void setMagicBand(boolean z) {
        this.magicBand = z;
    }

    public int getListIndex() {
        return this.listIndex;
    }

    public void setListIndex(int i) {
        this.listIndex = i;
    }

    public int getListSize() {
        return this.listSize;
    }

    public void setListSize(int i) {
        this.listSize = i;
    }

    public boolean isOneTrust() {
        return this.oneTrust;
    }

    public void setOneTrust(boolean z) {
        this.oneTrust = z;
    }
}
