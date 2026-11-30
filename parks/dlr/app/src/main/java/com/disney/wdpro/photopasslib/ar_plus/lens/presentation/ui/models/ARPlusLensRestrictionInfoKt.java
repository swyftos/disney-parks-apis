package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLens;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"transformToLensInfoDescription", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensRestrictionInfo;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "id", "", "iconUri", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensRestrictionInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensRestrictionInfo.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensRestrictionInfoKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n295#2,2:29\n*S KotlinDebug\n*F\n+ 1 ARPlusLensRestrictionInfo.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensRestrictionInfoKt\n*L\n17#1:29,2\n*E\n"})
public final class ARPlusLensRestrictionInfoKt {
    @Nullable
    public static final ARPlusLensRestrictionInfo transformToLensInfoDescription(@NotNull CBCameraScreenDocument cBCameraScreenDocument, @NotNull String str, @NotNull String str2) {
        Object next;
        Intrinsics.checkNotNullParameter(cBCameraScreenDocument, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "iconUri");
        List lenses = cBCameraScreenDocument.getLenses();
        if (lenses != null) {
            Iterator it = lenses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CBLens) next).getLensId(), str));
            CBLens cBLens = (CBLens) next;
            if (cBLens != null) {
                return new ARPlusLensRestrictionInfo(str, str2, cBLens.isGeolocated(), cBLens.getUseBiometricData());
            }
        }
        return null;
    }
}
