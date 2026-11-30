package com.disney.wdpro.ma.support.time.serialization;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/time/serialization/MALocalDateTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Ljava/time/LocalDate;", "<init>", "()V", "write", "", "output", "Lcom/google/gson/stream/JsonWriter;", "value", "read", "input", "Lcom/google/gson/stream/JsonReader;", "ma-time_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALocalDateTypeAdapter extends TypeAdapter<LocalDate> {
    @Nullable
    public LocalDate read(@Nullable JsonReader input) {
        String strNextString;
        if ((input != null ? input.peek() : null) == JsonToken.NULL) {
            return null;
        }
        if (input != null) {
            try {
                strNextString = input.nextString();
            } catch (DateTimeParseException unused) {
                return null;
            }
        } else {
            strNextString = null;
        }
        return LocalDate.parse(strNextString);
    }

    public void write(@Nullable JsonWriter output, @Nullable LocalDate value) {
        if (value == null) {
            if (output != null) {
                output.nullValue();
            }
        } else if (output != null) {
            try {
                output.value(DateTimeFormatter.ISO_LOCAL_DATE.format(value));
            } catch (DateTimeException unused) {
                output.value("");
            }
        }
    }
}
