package kj0;

import android.content.Context;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "isLocal", "", "entryId", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachments", TextBundle.TEXT_ENTRY, "", "c", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/AttachmentEntryKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n75#2:114\n1563#3:115\n1634#3,3:116\n87#4:119\n83#4,10:120\n94#4:161\n80#5,6:130\n87#5,3:145\n90#5,2:154\n94#5:160\n391#6,9:136\n400#6:156\n401#6,2:158\n4360#7,6:148\n1#8:157\n*S KotlinDebug\n*F\n+ 1 AttachmentEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/AttachmentEntryKt\n*L\n31#1:114\n33#1:115\n33#1:116,3\n39#1:119\n39#1:120,10\n39#1:161\n39#1:130,6\n39#1:145,3\n39#1:154,2\n39#1:160\n39#1:136,9\n39#1:156\n39#1:158,2\n39#1:148,6\n*E\n"})
public final class c {
    public static final void c(final boolean z, @NotNull final String str, @NotNull final List<? extends FileAsset> list, @Nullable final String str2, @Nullable n1.m mVar, final int i) {
        boolean z2;
        int i2;
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "entryId");
        Intrinsics.checkNotNullParameter(list, "attachments");
        n1.m mVarA = mVar.A(-739520385);
        if ((i & 6) == 0) {
            z2 = z;
            i2 = (mVarA.t(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str3) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str4) ? NewHope.SENDB_BYTES : 1024;
        }
        int i3 = 0;
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-739520385, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.AttachmentEntry (AttachmentEntry.kt:29)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            List<? extends FileAsset> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (FileAsset fileAsset : list2) {
                arrayList.add(TuplesKt.to(fileAsset.getFileMimeType(), l2.j.i(context, fileAsset.getFile())));
            }
            int size = arrayList.size();
            final int i4 = 0;
            while (i4 < size) {
                final Pair pair = (Pair) arrayList.get(i4);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, i3);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, i3));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
                z2.g.a aVar2 = z2.g.k0;
                Function0 function0A = aVar2.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                int i5 = size;
                z4.b(mVarA2, d0VarA, aVar2.e());
                z4.b(mVarA2, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                int i6 = i2 << 3;
                int i7 = i2;
                String str5 = null;
                int i8 = i4;
                ArrayList arrayList2 = arrayList;
                p003jj0.y0.h(null, z2, str3, p003jj0.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255), null, androidx.compose.foundation.layout.p2.e(zj0.a.a.a()), 0.0f, false, null, v1.v.e(-26279942, true, new Function2() { // from class: kj0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return c.d(list, i4, pair, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i6 & 896) | (i6 & 112) | 818085888, 337);
                if (str4 != null && str4.length() > 0) {
                    str5 = str4;
                }
                if (str5 == null) {
                    mVarA.s(-1173629328);
                } else {
                    mVarA.s(-1173629327);
                    t2.g(z, str, str4, null, null, mVarA, (i7 & 14) | 3072 | (i7 & 112) | ((i7 >> 3) & 896), 16);
                }
                mVarA.q();
                mVarA.i();
                i4 = i8 + 1;
                z2 = z;
                str3 = str;
                str4 = str2;
                arrayList = arrayList2;
                i2 = i7;
                i3 = 0;
                size = i5;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(z, str, list, str2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(List list, int i, Pair pair, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-26279942, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.AttachmentEntry.<anonymous>.<anonymous>.<anonymous> (AttachmentEntry.kt:46)");
            }
            FileAsset fileAsset = (FileAsset) list.get(i);
            if ((fileAsset instanceof FileAsset.ImageAsset) || (fileAsset instanceof FileAsset.PdfAsset)) {
                mVar.s(514784821);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                zj0.a.e eVar = zj0.a.e.a;
                p003jj0.v.k(i3.u(aVar, eVar.b(), eVar.h(), eVar.e(), eVar.e()), pair.getSecond(), null, null, null, (String) pair.getFirst(), mVar, 0, 28);
                mVar.q();
            } else {
                mVar.s(514804140);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                zj0.a.e eVar2 = zj0.a.e.a;
                mj0.d2.b(androidx.compose.foundation.layout.p2.n(i3.t(aVar2, eVar2.i(), eVar2.i()), zj0.a.c.a.f()), ((FileAsset) list.get(i)).getFileMimeType(), (String) pair.getFirst(), mVar, 0);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(boolean z, String str, List list, String str2, int i, n1.m mVar, int i2) {
        c(z, str, list, str2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
