package com.disney.wdpro.park.splash;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class d {
    private String animationFile;
    private int animationRaw;
    private Drawable backgroundDrawable;
    private int duration;
    private int fadeInDuration;
    private int fadeOutDuration;
    private Drawable logoDrawable;
    private Drawable sponsorDrawable;
    private int textColor;

    public static class a {
        private String animationFile;
        private int animationRaw;
        private int backgroundDrawable;
        private Context context;
        private int fadeInDuration;
        private int fadeOutDuration;
        private int logoDrawable;
        private int sponsorDrawable;
        private int textColor;
        private int totalDuration;

        public a(Context context) {
            this.context = context;
        }

        public d k() {
            s.e(this.totalDuration >= 0, "TotalDuration must be greater than zero");
            s.e(this.fadeInDuration >= 0, "TotalDuration must be greater than zero");
            s.e(this.fadeOutDuration >= 0, "TotalDuration must be greater than zero");
            return new d(this);
        }

        public a l(String str) {
            this.animationFile = str;
            return this;
        }

        public a m(int i) {
            this.backgroundDrawable = i;
            return this;
        }

        public a n(int i) {
            this.fadeInDuration = i;
            return this;
        }

        public a o(int i) {
            this.fadeOutDuration = i;
            return this;
        }

        public a p(int i) {
            this.logoDrawable = i;
            return this;
        }

        public a q(int i) {
            this.sponsorDrawable = i;
            return this;
        }

        public a r(int i) {
            this.textColor = i;
            return this;
        }

        public a s(int i) {
            this.totalDuration = i;
            return this;
        }
    }

    public String a() {
        return this.animationFile;
    }

    public Drawable b() {
        return this.backgroundDrawable;
    }

    public int c() {
        return this.duration;
    }

    public int d() {
        return this.fadeInDuration;
    }

    public int e() {
        return this.fadeOutDuration;
    }

    public Drawable f() {
        return this.logoDrawable;
    }

    public Drawable g() {
        return this.sponsorDrawable;
    }

    public int h() {
        return this.textColor;
    }

    private d(a aVar) {
        this.textColor = androidx.core.content.a.getColor(aVar.context, aVar.textColor);
        this.backgroundDrawable = androidx.core.content.a.getDrawable(aVar.context, aVar.backgroundDrawable);
        this.logoDrawable = androidx.core.content.a.getDrawable(aVar.context, aVar.logoDrawable);
        this.sponsorDrawable = androidx.core.content.a.getDrawable(aVar.context, aVar.sponsorDrawable);
        this.animationRaw = aVar.animationRaw;
        this.animationFile = aVar.animationFile;
        this.fadeInDuration = aVar.fadeInDuration;
        this.fadeOutDuration = aVar.fadeOutDuration;
        this.duration = (aVar.totalDuration - aVar.fadeInDuration) - aVar.fadeOutDuration;
    }
}
