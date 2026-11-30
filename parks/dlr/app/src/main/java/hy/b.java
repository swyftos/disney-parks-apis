package hy;

import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lhy/b;", "Lhy/a;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "activity", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;)V", "", DineCrashHelper.DINE_ERROR_LINK, "Lkotlin/Function1;", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry$b;", "Lkotlin/ExtensionFunctionType;", "navigationConfiguration", "", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lyq/a;", "destination", "a", "(Lyq/a;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final DaggerOptionalFoundationStackActivity activity;

    public b(@NotNull DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity) {
        Intrinsics.checkNotNullParameter(daggerOptionalFoundationStackActivity, "activity");
        this.activity = daggerOptionalFoundationStackActivity;
    }

    private final void c(String link, Function1<? super DeepLinkNavigationEntry.b, ? extends DeepLinkNavigationEntry.b> navigationConfiguration) {
        DeepLinkNavigationEntry.b bVar;
        if (navigationConfiguration == null) {
            Objects.toString(o0.a(this.activity, link));
            bVar = new DeepLinkNavigationEntry.b(o0.a(this.activity, link));
        } else {
            bVar = (DeepLinkNavigationEntry.b) navigationConfiguration.invoke(new DeepLinkNavigationEntry.b(o0.a(this.activity, link)));
        }
        this.activity.navigate("", bVar.k());
    }

    @Override // hy.a
    public void a(@Nullable yq.a destination, @Nullable Function1<? super DeepLinkNavigationEntry.b, ? extends DeepLinkNavigationEntry.b> navigationConfiguration) {
        if (destination != null) {
            c(destination.a(), navigationConfiguration);
        }
    }
}
