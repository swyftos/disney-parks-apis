package com.go.disney.disneycruise.vo;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.widget.adapter.ViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class TextSection implements RecyclerViewType {
    private int backgroundColor;
    private final String content;
    private final Type type;

    public enum Type {
        TITLE,
        BULLET,
        PARAGRAPH
    }

    public TextSection(String str, Type type) {
        this.content = str;
        this.type = type;
    }

    public String getContent() {
        return this.content;
    }

    public boolean isTitle() {
        return this.type == Type.TITLE;
    }

    public boolean isBullet() {
        return this.type == Type.BULLET;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public int getViewType() {
        return ViewType.ARTICLE_SECTION.ordinal();
    }
}
