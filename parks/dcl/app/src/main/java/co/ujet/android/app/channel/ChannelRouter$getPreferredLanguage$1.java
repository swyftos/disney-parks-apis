package co.ujet.android.app.channel;

import android.app.Activity;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.LocaleUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lco/ujet/android/clean/domain/language/usecase/ChooseLanguage$ResponseValue;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ChannelRouter$getPreferredLanguage$1 extends Lambda implements Function1<ChooseLanguage.ResponseValue, Unit> {
    public final /* synthetic */ ChannelRouter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelRouter$getPreferredLanguage$1(ChannelRouter channelRouter) {
        super(1);
        this.a = channelRouter;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(ChooseLanguage.ResponseValue responseValue) {
        ChannelRouter channelRouter = this.a;
        String str = responseValue.a;
        Intrinsics.checkNotNullExpressionValue(str, "it.languageCode");
        int i = ChannelRouter.G;
        Activity activityA = channelRouter.a();
        if (activityA != null) {
            LocaleUtil.a(activityA, str);
        }
        return Unit.INSTANCE;
    }
}
