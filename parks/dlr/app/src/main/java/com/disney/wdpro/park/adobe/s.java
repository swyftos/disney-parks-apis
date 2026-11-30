package com.disney.wdpro.park.adobe;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/adobe/s;", "", "Lkotlin/Function1;", "", "", "onComplete", "c", "(Lkotlin/jvm/functions/Function1;)V", "b", "()Ljava/lang/String;", "Lkotlin/Function0;", "resendMobilePushIdentifierToken", "a", "(Lkotlin/jvm/functions/Function0;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface s {
    void a(@NotNull Function0<Unit> resendMobilePushIdentifierToken);

    @NotNull
    String b();

    void c(@NotNull Function1<? super String, Unit> onComplete);
}
