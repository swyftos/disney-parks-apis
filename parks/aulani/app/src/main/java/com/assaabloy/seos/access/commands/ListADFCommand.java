package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class ListADFCommand implements Command<Map<Oid, Metadata>> {
    static final Oid SELECT_ALL_OID = new Oid(new byte[0]);
    private final boolean includeMetadata;
    private final Oid oidSelector;
    private final boolean onlyChangedAdfs;

    ListADFCommand(Oid oid, boolean z, boolean z2) {
        this.oidSelector = oid;
        this.includeMetadata = z;
        this.onlyChangedAdfs = z2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandListAdfCommand = SeosApduFactory.listAdfCommand(this.includeMetadata, this.onlyChangedAdfs);
        apduCommandListAdfCommand.setData(this.oidSelector.tlvEncode());
        return apduCommandListAdfCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public Map<Oid, Metadata> parseResponse(byte[] bArr) {
        try {
            HashMap map = new HashMap();
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            while (true) {
                SeosObject object = seosInputStream.readObject();
                while (object != null) {
                    SeosObject object2 = seosInputStream.readObject();
                    if (this.includeMetadata && (object2 instanceof Metadata)) {
                        map.put((Oid) object, (Metadata) object2);
                    } else {
                        map.put((Oid) object, null);
                        object = object2;
                    }
                }
                return map;
            }
        } catch (IOException e) {
            throw new SeosException("Failed to parse data", e);
        }
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("List ADFs {oidSelector=").append(this.oidSelector).append(", includeMetadata=").append(this.includeMetadata).append(", onlyChangedAdfs=").append(this.onlyChangedAdfs).append('}').toString();
    }
}
