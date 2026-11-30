package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles;

import com.disney.wdpro.ma.orion.cms.R;
import com.disney.wdpro.ma.support.couchbase_styles.MALocalFontResProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/styles/MALocalFontResProviderImpl;", "Lcom/disney/wdpro/ma/support/couchbase_styles/MALocalFontResProvider;", "<init>", "()V", "getLocalResForId", "", "fontId", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALocalFontResProviderImpl implements MALocalFontResProvider {
    @Inject
    public MALocalFontResProviderImpl() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public Integer getLocalResForId(@NotNull String fontId) {
        Intrinsics.checkNotNullParameter(fontId, "fontId");
        switch (fontId.hashCode()) {
            case 644297721:
                if (fontId.equals("Avenir-Black")) {
                    return Integer.valueOf(R.font.twdc_font_black_900);
                }
                return null;
            case 649630913:
                if (fontId.equals("Avenir-Heavy")) {
                    return Integer.valueOf(R.font.twdc_font_heavy);
                }
                return null;
            case 653449488:
                if (fontId.equals("Avenir-Light")) {
                    return Integer.valueOf(R.font.twdc_font_light);
                }
                return null;
            case 659174903:
                if (fontId.equals("Avenir-Roman")) {
                    return Integer.valueOf(R.font.twdc_font_light);
                }
                return null;
            default:
                return null;
        }
    }
}
