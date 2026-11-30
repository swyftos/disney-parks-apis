package com.disney.wdpro.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001b\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8F¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/NamePart;", "", "<init>", "()V", "type", "", "getType", "()Ljava/lang/String;", "text", "getText", "appliesTo", "", "getAppliesTo", "()Ljava/util/List;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NamePart {

    @Nullable
    private final List<String> appliesTo;

    @Nullable
    private final String text;

    @Nullable
    private final String type;

    @Nullable
    public final List<String> getAppliesTo() {
        List<String> list = this.appliesTo;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }
}
