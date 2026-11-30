package com.disney.wdpro.ma.support.core.common;

import android.content.Context;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", MMEConstants.EMPTY, "getNavigationIcon", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIcon;", "context", "Landroid/content/Context;", "style", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory$MANavigationIconStyle;", "MANavigationIconStyle", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MANavigationIconFactory {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory$MANavigationIconStyle;", MMEConstants.EMPTY, "<init>", "(Ljava/lang/String;I)V", "CLOSE", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public enum MANavigationIconStyle {
        CLOSE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MANavigationIconStyle> getEntries() {
            return $ENTRIES;
        }
    }

    MANavigationIcon getNavigationIcon(Context context, MANavigationIconStyle style);
}
