package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zziu extends zzit {

    @NotNull
    private final Function2 zza;

    @NotNull
    private final String zzb;

    public zziu(@NotNull Function2 function2, @NotNull String str, @Nullable Object obj) {
        super(obj);
        this.zza = function2;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzit
    public final boolean zza(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
        Collection collectionEmptyList;
        if (!Intrinsics.areEqual(method.getName(), this.zzb)) {
            return false;
        }
        zzyu zzyuVarZzf = zzyx.zzf();
        if (objArr != null) {
            collectionEmptyList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                zzyv zzyvVarZzf = zzyw.zzf();
                zzyvVarZzf.zzw(obj2.toString());
                collectionEmptyList.add((zzyw) zzyvVarZzf.zzk());
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        zzyuVarZzf.zze(collectionEmptyList);
        zzyx zzyxVar = (zzyx) zzyuVarZzf.zzk();
        Function2 function2 = this.zza;
        byte[] bArrZzd = zzyxVar.zzd();
        function2.invoke(objArr, zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        return true;
    }
}
