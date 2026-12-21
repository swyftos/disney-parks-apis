package com.amplitude.android.internal.locators;

import com.amplitude.android.utilities.ComposeUtils;
import com.amplitude.common.Logger;
import com.contentsquare.android.api.Currencies;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R-\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amplitude/android/internal/locators/ViewTargetLocators;", "", "()V", Currencies.AlphabeticCode.ALL_STR, "Lkotlin/Function1;", "Lcom/amplitude/common/Logger;", "", "Lcom/amplitude/android/internal/locators/ViewTargetLocator;", "getALL", "()Lkotlin/jvm/functions/Function1;", "ALL$delegate", "Lkotlin/Lazy;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewTargetLocators {

    @NotNull
    public static final ViewTargetLocators INSTANCE = new ViewTargetLocators();

    /* JADX INFO: renamed from: ALL$delegate, reason: from kotlin metadata */
    private static final Lazy ALL = LazyKt.lazy(new Function0() { // from class: com.amplitude.android.internal.locators.ViewTargetLocators$ALL$2
        public final Function1 invoke() {
            return new Function1() { // from class: com.amplitude.android.internal.locators.ViewTargetLocators$ALL$2.1
                public final List invoke(Logger logger) {
                    Intrinsics.checkNotNullParameter(logger, "logger");
                    ArrayList arrayList = new ArrayList();
                    if (ComposeUtils.isComposeAvailable$default(ComposeUtils.INSTANCE, null, 1, null)) {
                        arrayList.add(new ComposeViewTargetLocator(logger));
                    }
                    arrayList.add(new AndroidViewTargetLocator());
                    return arrayList;
                }
            };
        }
    });

    private ViewTargetLocators() {
    }

    @NotNull
    public final Function1<Logger, List<ViewTargetLocator>> getALL() {
        return (Function1) ALL.getValue();
    }
}
