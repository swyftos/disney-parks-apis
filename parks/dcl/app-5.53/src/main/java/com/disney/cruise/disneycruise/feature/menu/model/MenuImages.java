package com.disney.cruise.disneycruise.feature.menu.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuImages.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuImages;", "", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuHeroImage;", "hero", "<init>", "(Lcom/disney/cruise/disneycruise/feature/menu/model/MenuHeroImage;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuHeroImage;", "getHero", "()Lcom/disney/cruise/disneycruise/feature/menu/model/MenuHeroImage;", "setHero", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MenuImages {
    private MenuHeroImage hero;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MenuImages) && Intrinsics.areEqual(this.hero, ((MenuImages) other).hero);
    }

    public int hashCode() {
        MenuHeroImage menuHeroImage = this.hero;
        if (menuHeroImage == null) {
            return 0;
        }
        return menuHeroImage.hashCode();
    }

    public String toString() {
        return "MenuImages(hero=" + this.hero + ")";
    }

    public MenuImages(MenuHeroImage menuHeroImage) {
        this.hero = menuHeroImage;
    }

    public final MenuHeroImage getHero() {
        return this.hero;
    }
}
