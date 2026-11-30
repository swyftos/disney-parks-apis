package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class GetSeosObjectCommand<T extends SeosObject> implements Command<T> {
    private final SeosObjects<T> objectDescription;

    GetSeosObjectCommand(SeosObjects<T> seosObjects) {
        this.objectDescription = seosObjects;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.getDataCommand(this.objectDescription.tagDescriptor().asBytes());
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public T parseResponse(byte[] bArr) {
        try {
            T t = (T) new SeosInputStream(bArr).readObject(this.objectDescription.tagDescriptor().tag());
            if (t == null) {
                return null;
            }
            return t;
        } catch (IOException e) {
            throw new SeosException("Failed to read command result", e);
        } catch (ClassCastException e2) {
            throw new SeosException("Invalid Seos object class", e2);
        }
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return true;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Get Data {tag=").append(this.objectDescription.tagDescriptor().tag().toHexString()).append('}').toString();
    }
}
