package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class ListADFCommand implements Command<Map<Oid, Metadata>> {
    static final Oid SELECT_ALL_OID = new Oid(new byte[0]);
    private final boolean includeMetadata;
    private final List<Oid> oidSelector;
    private final boolean onlyChangedAdfs;

    ListADFCommand(Oid oid, boolean z, boolean z2) {
        this((List<Oid>) Collections.singletonList(oid), z, z2);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) throws IOException {
        ApduCommand apduCommandListAdfCommand = SeosApduFactory.listAdfCommand(this.includeMetadata, this.onlyChangedAdfs);
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<Oid> it = this.oidSelector.iterator();
        while (it.hasNext()) {
            fluentOutputStream.write(it.next().tlvEncode());
        }
        apduCommandListAdfCommand.setData(fluentOutputStream.toByteArray());
        return apduCommandListAdfCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("List ADFs {oidSelector=");
        sb.append(this.oidSelector);
        sb.append(", includeMetadata=");
        sb.append(this.includeMetadata);
        sb.append(", onlyChangedAdfs=");
        sb.append(this.onlyChangedAdfs);
        sb.append('}');
        return sb.toString();
    }

    ListADFCommand(List<Oid> list, boolean z, boolean z2) {
        this.oidSelector = list;
        this.includeMetadata = z;
        this.onlyChangedAdfs = z2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public Map<Oid, Metadata> parseResponse(byte[] bArr) {
        try {
            HashMap map = new HashMap();
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            SeosObject object = seosInputStream.readObject();
            while (object != null) {
                SeosObject object2 = seosInputStream.readObject();
                if (this.includeMetadata && (object2 instanceof Metadata)) {
                    map.put((Oid) object, (Metadata) object2);
                    object = seosInputStream.readObject();
                } else {
                    map.put((Oid) object, null);
                    object = object2;
                }
            }
            return map;
        } catch (IOException e) {
            throw new SeosException("Failed to parse data", e);
        }
    }
}
