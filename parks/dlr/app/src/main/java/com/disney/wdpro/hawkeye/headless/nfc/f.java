package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/f;", StringUtils.EMPTY, "Landroid/nfc/Tag;", "tag", StringUtils.EMPTY, StringUtils.EMPTY, "techSortPriority", "Lst/a;", "b", "(Landroid/nfc/Tag;Ljava/util/List;)Lst/a;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface f {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ st.a a(f fVar, Tag tag, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeGuestId");
        }
        if ((i & 2) != 0) {
            list = CollectionsKt.listOf(new String[]{MifareUltralight.class.getName(), IsoDep.class.getName(), Ndef.class.getName()});
        }
        return fVar.b(tag, list);
    }

    @NotNull
    st.a b(@Nullable Tag tag, @NotNull List<String> techSortPriority);
}
