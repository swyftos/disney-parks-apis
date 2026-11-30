package e80;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface s extends Serializable {
    String getId();

    String getValue();

    default String n2() {
        return getId();
    }
}
