package com.go.disney.disneycruise.athome.network;

import com.disney.wdpro.httpclient.Decoder;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileServiceDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/network/FileServiceDecoder;", "Lcom/disney/wdpro/httpclient/Decoder$FileDecoder;", "<init>", "()V", "decodeFile", "", "inputFile", "Ljava/io/File;", "type", "Ljava/lang/reflect/Type;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FileServiceDecoder extends Decoder.FileDecoder {
    public static final int $stable = 0;

    public Object decodeFile(File inputFile, Type type) throws IOException {
        Intrinsics.checkNotNullParameter(inputFile, "inputFile");
        Intrinsics.checkNotNullParameter(type, "type");
        return FilesKt.readBytes(inputFile);
    }
}
