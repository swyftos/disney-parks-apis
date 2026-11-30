package com.disney.wdpro.ma.das.services.adapters;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/services/adapters/LocalDateTimeTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Ljava/time/LocalDateTime;", "<init>", "()V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "read", "input", "Lcom/google/gson/stream/JsonReader;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class LocalDateTimeTypeAdapter extends TypeAdapter<LocalDateTime> {
    @NotNull
    public LocalDateTime read(@NotNull JsonReader input) {
        Intrinsics.checkNotNullParameter(input, "input");
        LocalDateTime localDateTime = LocalDateTime.parse(input.nextString());
        Intrinsics.checkNotNullExpressionValue(localDateTime, "parse(...)");
        return localDateTime;
    }

    public void write(@NotNull JsonWriter out, @NotNull LocalDateTime value) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(value, "value");
        out.value(DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(value));
    }
}
