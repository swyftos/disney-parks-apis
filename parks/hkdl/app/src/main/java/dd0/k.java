package dd0;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class k implements Externalizable {
    private static final long serialVersionUID = 1;
    private List<j> a = new ArrayList();

    public int a() {
        return this.a.size();
    }

    public List<j> b() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            j jVar = new j();
            jVar.readExternal(objectInput);
            this.a.add(jVar);
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        int iA = a();
        objectOutput.writeInt(iA);
        for (int i = 0; i < iA; i++) {
            this.a.get(i).writeExternal(objectOutput);
        }
    }
}
