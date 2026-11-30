package kotlin.reflect.jvm.internal.impl.km;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface KmDeclarationContainer {
    List<KmFunction> getFunctions();

    List<KmProperty> getProperties();

    List<KmTypeAlias> getTypeAliases();
}
