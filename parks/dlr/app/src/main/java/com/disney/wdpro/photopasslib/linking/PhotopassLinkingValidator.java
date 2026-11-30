package com.disney.wdpro.photopasslib.linking;

import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import java.util.List;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y70.a;
import y70.b;
import y70.d;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopasslib/linking/PhotopassLinkingValidator;", "Ly70/d;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/linking/PhotopassAccountValidator;", "photopassAccountValidator", "<init>", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;Lcom/disney/wdpro/photopasslib/linking/PhotopassAccountValidator;)V", "Ly70/b;", "getType", "()Ly70/b;", "Ly70/a;", "getValidator", "()Ly70/a;", "", "", "provideInitialValidationRegex", "()Ljava/util/List;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "Lcom/disney/wdpro/photopasslib/linking/PhotopassAccountValidator;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotopassLinkingValidator implements d {
    private static final int PHOTOPASS_ID_CODE_LENGTH = 16;

    @NotNull
    private static final Pattern PHOTOPASS_ID_CODE_MATCHER;
    private static final Pattern RIDE_ID_MATCHER;
    private static final int RIDE_ID_NUMBER_LENGTH = 7;

    @NotNull
    private final PhotoPassConfig photoPassConfig;

    @NotNull
    private final PhotopassAccountValidator photopassAccountValidator;
    public static final int $stable = 8;

    static {
        Pattern patternCompile = Pattern.compile("([A-Z0-9 ]{16})");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        PHOTOPASS_ID_CODE_MATCHER = patternCompile;
        RIDE_ID_MATCHER = Pattern.compile("(^[A-Z][A-Z0-9 ]{7})");
    }

    @Inject
    public PhotopassLinkingValidator(@NotNull PhotoPassConfig photoPassConfig, @NotNull PhotopassAccountValidator photopassAccountValidator) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "photoPassConfig");
        Intrinsics.checkNotNullParameter(photopassAccountValidator, "photopassAccountValidator");
        this.photoPassConfig = photoPassConfig;
        this.photopassAccountValidator = photopassAccountValidator;
    }

    @NotNull
    public b getType() {
        return b.PHOTOPASS_VALIDATOR;
    }

    @NotNull
    public a getValidator() {
        return this.photopassAccountValidator;
    }

    @Nullable
    public List<String> provideInitialValidationRegex() {
        if (this.photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW) {
            return CollectionsKt.listOf(PHOTOPASS_ID_CODE_MATCHER.pattern());
        }
        return this.photoPassConfig.getParkAffiliation() == PhotoPassPark.DLR ? CollectionsKt.listOf(new String[]{RIDE_ID_MATCHER.pattern(), PHOTOPASS_ID_CODE_MATCHER.pattern()}) : CollectionsKt.emptyList();
    }
}
