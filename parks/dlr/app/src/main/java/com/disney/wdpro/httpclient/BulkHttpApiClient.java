package com.disney.wdpro.httpclient;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Charsets;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\rB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/httpclient/BulkHttpApiClient;", "", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/l;", "httpClient", "", "serviceBaseUrl", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/l;Ljava/lang/String;)V", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/l;", "Ljava/lang/String;", "BulkResponseBodyDeserializer", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BulkHttpApiClient {

    @NotNull
    private final l httpClient;

    @NotNull
    private y oAuthApiClient;

    @NotNull
    private String serviceBaseUrl;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030\fR\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/httpclient/BulkHttpApiClient$BulkResponseBodyDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/httpclient/d;", "Lcom/google/gson/JsonElement;", "jsonElement", "Ljava/lang/reflect/Type;", "typeOF", "Lcom/google/gson/JsonDeserializationContext;", "context", "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/disney/wdpro/httpclient/d;", "", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "requests", "Ljava/util/List;", "", "index", "I", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BulkResponseBodyDeserializer implements JsonDeserializer<d> {
        private int index;

        @NotNull
        private final List<l.d<?>> requests;

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d deserialize(@NotNull JsonElement jsonElement, @Nullable Type typeOF, @Nullable JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            List<l.d<?>> list = this.requests;
            int i = this.index;
            this.index = i + 1;
            l.d<?> dVar = list.get(i);
            try {
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                byte[] bytes = asString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return new d(dVar.decoder.decode(new ByteArrayInputStream(bytes), dVar.payloadClass));
            } catch (IOException e) {
                throw new JsonParseException(e);
            }
        }
    }

    @Inject
    public BulkHttpApiClient(@NotNull y yVar, @NotNull l lVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(lVar, "httpClient");
        Intrinsics.checkNotNullParameter(str, "serviceBaseUrl");
        this.oAuthApiClient = yVar;
        this.httpClient = lVar;
        this.serviceBaseUrl = str;
    }
}
