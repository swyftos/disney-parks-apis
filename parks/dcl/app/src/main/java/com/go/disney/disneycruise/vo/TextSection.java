package com.go.disney.disneycruise.vo;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.widget.adapter.ViewType;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.ARTICLE_SECTION.ordinal();
    }
}
