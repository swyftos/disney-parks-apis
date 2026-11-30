package org.apache.tika.pipes.emitter;

import java.io.IOException;
import java.util.List;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class EmptyEmitter implements Emitter {
    @Override // org.apache.tika.pipes.emitter.Emitter
    public void emit(String str, List<Metadata> list, ParseContext parseContext) throws TikaEmitterException, IOException {
    }

    @Override // org.apache.tika.pipes.emitter.Emitter
    public String getName() {
        return "empty";
    }

    @Override // org.apache.tika.pipes.emitter.Emitter
    public void emit(List<? extends EmitData> list) throws TikaEmitterException, IOException {
    }
}
