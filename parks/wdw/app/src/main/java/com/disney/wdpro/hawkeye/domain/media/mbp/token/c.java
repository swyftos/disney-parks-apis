package com.disney.wdpro.hawkeye.domain.media.mbp.token;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/c;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "vid", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getVid", "()Ljava/lang/String;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends Exception {

    @Nullable
    private final String vid;

    public c(@Nullable String str) {
        super("Token not found for vid: " + str);
        this.vid = str;
    }
}
