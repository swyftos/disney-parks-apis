package com.disney.wdpro.share_lib;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ShareContent {
    private Builder builder;

    public static class Builder {
        private String description;
        private String imageUrl;
        private Bitmap miniProgramBackgroundImage;
        private String miniProgramPage;
        private ArrayList<Uri> mutiImageUri;
        private String title;
        private Uri videoUri;
        private String webPageUrl;

        public ShareContent build() {
            return new ShareContent(this);
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder setMiniProgramBackgroundImage(Bitmap bitmap) {
            this.miniProgramBackgroundImage = bitmap;
            return this;
        }

        public Builder setMiniProgramPage(String str) {
            this.miniProgramPage = str;
            return this;
        }

        public Builder setMutiImageUri(ArrayList<Uri> arrayList) {
            this.mutiImageUri = arrayList;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setVideoUri(Uri uri) {
            this.videoUri = uri;
            return this;
        }

        public Builder setWebPageUrl(String str) {
            this.webPageUrl = str;
            return this;
        }
    }

    public ShareContent(Builder builder) {
        this.builder = builder;
    }

    public String getDescription() {
        return this.builder.description;
    }

    public String getImageUrl() {
        return this.builder.imageUrl;
    }

    public Bitmap getMiniProgramBackgroundImage() {
        return this.builder.miniProgramBackgroundImage;
    }

    public String getMiniProgramPage() {
        return this.builder.miniProgramPage;
    }

    public ArrayList<Uri> getMutiImageUri() {
        return this.builder.mutiImageUri;
    }

    public String getTitle() {
        return this.builder.title;
    }

    public Uri getVideoUri() {
        return this.builder.videoUri;
    }

    public String getWebPageUrl() {
        return this.builder.webPageUrl;
    }
}
