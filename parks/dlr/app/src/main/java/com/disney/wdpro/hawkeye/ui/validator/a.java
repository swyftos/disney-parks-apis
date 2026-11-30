package com.disney.wdpro.hawkeye.ui.validator;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y70.d;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/validator/a;", "Ly70/d;", "Lcom/disney/wdpro/hawkeye/ui/validator/b;", "magicBandValidator", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/validator/b;)V", "Ly70/a;", "getValidator", "()Ly70/a;", "", "", "provideInitialValidationRegex", "()Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/validator/b;", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements d {

    @NotNull
    private static final Pattern MAGIC_BAND_ID_MATCHER;

    @NotNull
    private final b magicBandValidator;
    public static final int $stable = 8;

    static {
        Pattern patternCompile = Pattern.compile("([A-Z0-9]{12})");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        MAGIC_BAND_ID_MATCHER = patternCompile;
    }

    public a(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "magicBandValidator");
        this.magicBandValidator = bVar;
    }

    @NotNull
    public y70.a getValidator() {
        return this.magicBandValidator;
    }

    @NotNull
    public List<String> provideInitialValidationRegex() {
        return CollectionsKt.listOf(MAGIC_BAND_ID_MATCHER.pattern());
    }
}
