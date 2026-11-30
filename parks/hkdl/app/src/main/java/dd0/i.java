package dd0;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class i implements Externalizable {
    private static final long serialVersionUID = 1;
    private boolean a;
    private boolean c;
    private boolean f;
    private boolean h;
    private boolean j;
    private String b = "";
    private String d = "";
    private List<String> e = new ArrayList();
    private String g = "";
    private boolean i = false;
    private String k = "";

    public int a() {
        return this.e.size();
    }

    @Deprecated
    public int b() {
        return a();
    }

    public i c(String str) {
        this.j = true;
        this.k = str;
        return this;
    }

    public i d(String str) {
        this.c = true;
        this.d = str;
        return this;
    }

    public i e(String str) {
        this.f = true;
        this.g = str;
        return this;
    }

    public i f(boolean z) {
        this.h = true;
        this.i = z;
        return this;
    }

    public i g(String str) {
        this.a = true;
        this.b = str;
        return this;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        g(objectInput.readUTF());
        d(objectInput.readUTF());
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.e.add(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            e(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            c(objectInput.readUTF());
        }
        f(objectInput.readBoolean());
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.b);
        objectOutput.writeUTF(this.d);
        int iB = b();
        objectOutput.writeInt(iB);
        for (int i = 0; i < iB; i++) {
            objectOutput.writeUTF(this.e.get(i));
        }
        objectOutput.writeBoolean(this.f);
        if (this.f) {
            objectOutput.writeUTF(this.g);
        }
        objectOutput.writeBoolean(this.j);
        if (this.j) {
            objectOutput.writeUTF(this.k);
        }
        objectOutput.writeBoolean(this.i);
    }
}
