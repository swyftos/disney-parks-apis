package com.disney.wdpro.facilityui.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/model/MerchandiseItem;", "Ljava/io/Serializable;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "image", "", "Lcom/disney/wdpro/facilityui/model/DishImage;", "getImage", "()Ljava/util/List;", "setImage", "(Ljava/util/List;)V", "router", "getRouter", "setRouter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MerchandiseItem implements Serializable {
    private List<DishImage> image;
    private String title = "";
    private String router = "";

    public final List<DishImage> getImage() {
        return this.image;
    }

    public final String getRouter() {
        return this.router;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setImage(List<DishImage> list) {
        this.image = list;
    }

    public final void setRouter(String str) {
        this.router = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
