package com.disney.hkdlcore.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.wdpro.httpclient.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\f\u0012\u0004\u0012\u00028\u00000\bR\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", C4Constants.LogDomain.DEFAULT, "url", "Ljava/lang/Class;", "responseType", "Lcom/disney/wdpro/httpclient/l$d;", "builderForHttpMethod", "(Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;Lcom/disney/wdpro/httpclient/l;Ljava/lang/String;Ljava/lang/Class;)Lcom/disney/wdpro/httpclient/l$d;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HTTPMethodXKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HTTPMethod.values().length];
            try {
                iArr[HTTPMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HTTPMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HTTPMethod.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HTTPMethod.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> l.d<T> builderForHttpMethod(HTTPMethod hTTPMethod, l lVar, String str, Class<T> cls) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hTTPMethod, "<this>");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(cls, "responseType");
        int i = WhenMappings.$EnumSwitchMapping$0[hTTPMethod.ordinal()];
        if (i == 1) {
            l.d<T> dVarG = lVar.g(str, cls);
            Intrinsics.checkNotNullExpressionValue(dVarG, "get(...)");
            return dVarG;
        }
        if (i == 2) {
            l.d<T> dVarI = lVar.i(str, cls);
            Intrinsics.checkNotNullExpressionValue(dVarI, "post(...)");
            return dVarI;
        }
        if (i == 3) {
            l.d<T> dVarJ = lVar.j(str, cls);
            Intrinsics.checkNotNullExpressionValue(dVarJ, "put(...)");
            return dVarJ;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        l.d<T> dVarF = lVar.f(str, cls);
        Intrinsics.checkNotNullExpressionValue(dVarF, "delete(...)");
        return dVarF;
    }
}
