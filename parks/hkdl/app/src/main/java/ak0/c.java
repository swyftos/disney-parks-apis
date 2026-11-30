package ak0;

import android.content.Context;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vncoredata.data.Device;
import java.util.ArrayList;
import java.util.List;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "isLocal", "", "entryId", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachments", "text", "", "c", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/AttachmentEntryKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n75#2:114\n1563#3:115\n1634#3,3:116\n87#4:119\n83#4,10:120\n94#4:161\n80#5,6:130\n87#5,3:145\n90#5,2:154\n94#5:160\n391#6,9:136\n400#6:156\n401#6,2:158\n4360#7,6:148\n1#8:157\n*S KotlinDebug\n*F\n+ 1 AttachmentEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/AttachmentEntryKt\n*L\n31#1:114\n33#1:115\n33#1:116,3\n39#1:119\n39#1:120,10\n39#1:161\n39#1:130,6\n39#1:145,3\n39#1:154,2\n39#1:160\n39#1:136,9\n39#1:156\n39#1:158,2\n39#1:148,6\n*E\n"})
public final class c {
    public static final void c(final boolean z, final String str, final List<? extends FileAsset> list, final String str2, Composer composer, final int i) {
        boolean z2;
        int i2;
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "entryId");
        Intrinsics.checkNotNullParameter(list, "attachments");
        Composer composerD = composer.D(-739520385);
        if ((i & 6) == 0) {
            z2 = z;
            i2 = (composerD.w(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(list) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(str4) ? 2048 : 1024;
        }
        int i3 = 0;
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-739520385, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.AttachmentEntry (AttachmentEntry.kt:29)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            List<? extends FileAsset> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (FileAsset fileAsset : list2) {
                arrayList.add(TuplesKt.to(fileAsset.getFileMimeType(), i2.j.i(context, fileAsset.getFile())));
            }
            int size = arrayList.size();
            final int i4 = 0;
            while (i4 < size) {
                final Pair pair = (Pair) arrayList.get(i4);
                Modifier.a aVar = Modifier.a;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, i3);
                int iHashCode = Long.hashCode(k1.g.b(composerD, i3));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
                w2.g.a aVar2 = w2.g.y0;
                Function0 function0A = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                int i5 = size;
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                Function2 function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                int i6 = i2 << 3;
                int i7 = i2;
                String str5 = null;
                int i8 = i4;
                ArrayList arrayList2 = arrayList;
                p003zj0.y0.h(null, z2, str3, p003zj0.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE), null, androidx.compose.foundation.layout.o2.e(pk0.a.a.a()), 0.0f, false, null, s1.v.e(-26279942, true, new Function2() { // from class: ak0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return c.d(list, i4, pair, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i6 & 896) | (i6 & 112) | 818085888, 337);
                if (str4 != null && str4.length() > 0) {
                    str5 = str4;
                }
                if (str5 == null) {
                    composerD.v(-1173629328);
                } else {
                    composerD.v(-1173629327);
                    t2.g(z, str, str4, null, null, composerD, (i7 & 14) | 3072 | (i7 & 112) | ((i7 >> 3) & 896), 16);
                }
                composerD.t();
                composerD.l();
                i4 = i8 + 1;
                z2 = z;
                str3 = str;
                str4 = str2;
                arrayList = arrayList2;
                i2 = i7;
                i3 = 0;
                size = i5;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(z, str, list, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(List list, int i, Pair pair, Composer composer, int i2) {
        if (composer.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-26279942, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.AttachmentEntry.<anonymous>.<anonymous>.<anonymous> (AttachmentEntry.kt:46)");
            }
            FileAsset fileAsset = (FileAsset) list.get(i);
            if ((fileAsset instanceof FileAsset.ImageAsset) || (fileAsset instanceof FileAsset.PdfAsset)) {
                composer.v(514784821);
                Modifier.a aVar = Modifier.a;
                pk0.a.e eVar = pk0.a.e.a;
                p003zj0.v.k(g3.u(aVar, eVar.b(), eVar.h(), eVar.e(), eVar.e()), pair.getSecond(), null, null, null, (String) pair.getFirst(), composer, 0, 28);
                composer.t();
            } else {
                composer.v(514804140);
                Modifier.a aVar2 = Modifier.a;
                pk0.a.e eVar2 = pk0.a.e.a;
                ck0.d2.b(androidx.compose.foundation.layout.o2.n(g3.t(aVar2, eVar2.i(), eVar2.i()), pk0.a.c.a.f()), ((FileAsset) list.get(i)).getFileMimeType(), (String) pair.getFirst(), composer, 0);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(boolean z, String str, List list, String str2, int i, Composer composer, int i2) {
        c(z, str, list, str2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
