package gq;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/n;", "", "a", "(Lcom/disney/wdpro/commons/n;)Ljava/lang/String;", "", "", "b", "([I)Z", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeneralExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralExt.kt\ncom/disney/wdpro/dinecheckin/ext/GeneralExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n295#2,2:131\n2423#2,14:133\n774#2:147\n865#2,2:148\n*S KotlinDebug\n*F\n+ 1 GeneralExt.kt\ncom/disney/wdpro/dinecheckin/ext/GeneralExtKt\n*L\n72#1:131,2\n76#1:133,14\n83#1:147\n83#1:148,2\n*E\n"})
public final class d {
    public static final String a(com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.h() + "-Android-" + nVar.f();
    }

    public static final boolean b(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return !ArraysKt.contains(iArr, -1);
    }
}
