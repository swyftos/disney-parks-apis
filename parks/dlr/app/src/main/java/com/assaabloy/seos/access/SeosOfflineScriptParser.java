package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.PseudoRandomAuthentication;
import com.assaabloy.seos.access.internal.b.f;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SeosOfflineScriptParser {
    private static final byte[] $$a = {118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 54, 5, 3, 5, 17, 3, -66, 56, 15, 1, 3, -9, 16, -7, 18, -66, 37, 38, -11, 19, -14, 14, SeosApduFactory.INS_FS_OPS, 18, 16, -7, 14, 1, -41, 55, 2, -9, 0, 12, 9, -8, -3, 1, 22, -8, 9, 2};
    private static final int $$b = 118;
    private final SeosOfflineScript script;

    public SeosOfflineScriptParser(ScriptParameters scriptParameters) {
        this.script = new SeosOfflineScript(scriptParameters);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void a(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 2
            int r5 = 3 - r5
            byte[] r0 = com.assaabloy.seos.access.SeosOfflineScriptParser.$$a
            int r7 = r7 * 4
            int r1 = r7 + 61
            int r6 = r6 * 4
            int r6 = 99 - r6
            byte[] r1 = new byte[r1]
            int r7 = r7 + 60
            r2 = 0
            if (r0 != 0) goto L19
            r3 = r6
            r6 = r7
            r4 = r2
            goto L2d
        L19:
            r3 = r2
        L1a:
            int r5 = r5 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L2b
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L2b:
            r3 = r0[r5]
        L2d:
            int r6 = r6 + r3
            int r6 = r6 + (-3)
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosOfflineScriptParser.a(byte, short, byte, java.lang.Object[]):void");
    }

    private static List<ApduCommand> chainCommand(ApduCommand apduCommand, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int iMin = Math.min(ApduCommand.APDU_DATA_MAX_LENGTH, byteArrayInputStream.available());
            byte[] bArr2 = new byte[iMin];
            if (byteArrayInputStream.read(bArr2, 0, iMin) != iMin) {
                throw new IllegalStateException("Failed to read expected length from data");
            }
            ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(false, byteArrayInputStream.available() > 0);
            apduCommandCopyWithoutData.setData(bArr2);
            arrayList.add(apduCommandCopyWithoutData);
        }
        return arrayList;
    }

    private byte[] decryptBody(o oVar, ByteArrayOutputStream byteArrayOutputStream, ApduCommand apduCommand) {
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!apduCommand.usesSecureMessaging()) {
            return byteArray;
        }
        f fVarD = f.d(byteArray);
        f.b bVar = f.b.CRYPTOGRAM;
        return (fVarD.b(bVar) == null || oVar == null) ? byteArray : oVar.d(ArrayUtils.copy(fVarD.b(bVar).b));
    }

    public List<ApduCommand> decrypt(List<ApduCommand> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        o oVar = null;
        for (int i = 0; i < list.size(); i++) {
            Command command = this.script.commandStates().get(Integer.valueOf(i));
            if (command == null) {
                ApduCommand apduCommand = list.get(i);
                byteArrayOutputStream.write(apduCommand.getData(), 0, apduCommand.getData().length);
                if (!apduCommand.isChained()) {
                    byte[] bArrDecryptBody = decryptBody(oVar, byteArrayOutputStream, apduCommand);
                    byteArrayOutputStream.reset();
                    arrayList.addAll(chainCommand(apduCommand, bArrDecryptBody));
                }
            } else {
                byte b = $$a[54];
                byte b2 = b;
                Object[] objArr = new Object[1];
                a(b, b2, b2, objArr);
                if (Class.forName((String) objArr[0]).isInstance(command)) {
                    ((PseudoRandomAuthentication) command).initIfdRandomsFromApduCommand(list.get(i));
                    oVar = (o) command.parseResponse(null);
                }
            }
        }
        return arrayList;
    }
}
