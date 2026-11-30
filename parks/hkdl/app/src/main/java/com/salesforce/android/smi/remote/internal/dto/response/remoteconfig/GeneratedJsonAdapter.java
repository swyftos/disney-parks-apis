package com.salesforce.android.smi.remote.internal.dto.response.remoteconfig;

import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.remote.internal.dto.response.remoteconfig.RemoteConfigurationResponseJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/remoteconfig/RemoteConfigurationResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/remote/internal/dto/response/remoteconfig/RemoteConfigurationResponse;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/remote/internal/dto/response/remoteconfig/RemoteConfigurationResponse;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/remote/internal/dto/response/remoteconfig/RemoteConfigurationResponse;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "remoteConfigurationAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "longAdapter", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<RemoteConfigurationResponse> {
    private final JsonAdapter<Long> longAdapter;
    private final i.a options;
    private final JsonAdapter<RemoteConfiguration> remoteConfigurationAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"embeddedServiceConfig", "timestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<RemoteConfiguration> jsonAdapterF = qVar.f(RemoteConfiguration.class, SetsKt.emptySet(), "embeddedServiceConfig");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.remoteConfigurationAdapter = jsonAdapterF;
        JsonAdapter<Long> jsonAdapterF2 = qVar.f(Long.TYPE, SetsKt.emptySet(), "timestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.longAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(49);
        sb.append("GeneratedJsonAdapter(");
        sb.append("RemoteConfigurationResponse");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public RemoteConfigurationResponse m136fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        RemoteConfiguration remoteConfiguration = null;
        Long l = null;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                remoteConfiguration = (RemoteConfiguration) this.remoteConfigurationAdapter.fromJson(reader);
                if (remoteConfiguration == null) {
                    f fVarX = a.x("embeddedServiceConfig", "embeddedServiceConfig", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1 && (l = (Long) this.longAdapter.fromJson(reader)) == null) {
                f fVarX2 = a.x("timestamp", "timestamp", reader);
                Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                throw fVarX2;
            }
        }
        reader.i();
        if (remoteConfiguration == null) {
            f fVarO = a.o("embeddedServiceConfig", "embeddedServiceConfig", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        if (l != null) {
            return new RemoteConfigurationResponse(remoteConfiguration, l.longValue());
        }
        f fVarO2 = a.o("timestamp", "timestamp", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, RemoteConfigurationResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("embeddedServiceConfig");
        this.remoteConfigurationAdapter.toJson(writer, value_.getEmbeddedServiceConfig());
        writer.B("timestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.q();
    }
}
