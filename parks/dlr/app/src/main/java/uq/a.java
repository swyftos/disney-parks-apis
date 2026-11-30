package uq;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Luq/a;", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "Lyr/l;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", StringUtils.EMPTY, "placeholderImage", StringUtils.EMPTY, "defaultPeptasiaIconSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "defaultVideoLoopMode", StringUtils.EMPTY, "deviceDpi", "<init>", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)V", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends MADefaultAssetDocumentToAssetTypeMapper<l> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull o oVar, @Nullable Integer num, @Nullable Float f, @NotNull MAAssetType.MAVideoLoopMode mAVideoLoopMode, @NotNull String str) {
        super(oVar, num, f, mAVideoLoopMode, str);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(str, "deviceDpi");
    }
}
