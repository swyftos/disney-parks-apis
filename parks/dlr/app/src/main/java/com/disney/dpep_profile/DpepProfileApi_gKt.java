package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.StandardMethodCodec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"DpepProfileApiPigeonMethodCodec", "Lio/flutter/plugin/common/StandardMethodCodec;", "getDpepProfileApiPigeonMethodCodec", "()Lio/flutter/plugin/common/StandardMethodCodec;", "dpep_profile_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepProfileApi_gKt {

    @NotNull
    private static final StandardMethodCodec DpepProfileApiPigeonMethodCodec = new StandardMethodCodec(new DpepProfileApiPigeonCodec());

    @NotNull
    public static final StandardMethodCodec getDpepProfileApiPigeonMethodCodec() {
        return DpepProfileApiPigeonMethodCodec;
    }
}
