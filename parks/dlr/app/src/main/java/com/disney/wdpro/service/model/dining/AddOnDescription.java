package com.disney.wdpro.service.model.dining;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AddOnDescription implements Serializable {
    private static final long serialVersionUID = 1;
    private String id;
    private String text;
    private String type;

    public static class Builder {
        private String id;
        private String text;
        private String type;

        public AddOnDescription build() {
            return new AddOnDescription(this);
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setText(String str) {
            this.text = str;
            return this;
        }

        public Builder setType(String str) {
            this.type = str;
            return this;
        }
    }

    public String getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public String getType() {
        return this.type;
    }

    private AddOnDescription(Builder builder) {
        this.id = builder.id;
        this.text = builder.text;
        this.type = builder.type;
    }
}
