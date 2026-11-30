package s60;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class a implements Serializable {
    protected String imageURL;
    protected boolean lights;
    protected String message;
    protected boolean sound;
    protected String title;
    protected boolean vibrate;

    protected a() {
    }

    public String a() {
        return this.message;
    }

    public String b() {
        return this.title;
    }
}
