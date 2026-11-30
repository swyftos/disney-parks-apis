package com.assaabloy.seos.access.domain;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class ParserFactory {
    ParserFactory() {
    }

    static List<Parsable> registeredParsers(DataObject.Verifier verifier) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Metadata.Parser());
        arrayList.add(new Oid.Parser());
        arrayList.add(new Diversifier.Parser());
        arrayList.add(new EndpointParameters.Parser());
        arrayList.add(new AuthenticationInfo.Parser());
        arrayList.add(new SeosHotp.Parser());
        arrayList.add(new AccessListObject.Parser());
        arrayList.add(new PlainPrivacyKeysetObject.Parser());
        arrayList.add(new PlainAuthenticationKeysetObject.Parser());
        arrayList.add(new AkeKeysetObject.Parser());
        arrayList.add(new LastAccessedDisabledAdf.Parser());
        arrayList.add(new MemoryQuota.Parser());
        arrayList.add(new AdfChangedFlag.Parser());
        arrayList.add(new OtpValue.Parser());
        arrayList.add(new OtpCounter.Parser());
        arrayList.add(new DataObject.Parser(verifier));
        arrayList.add(new Otp.OtpParser());
        arrayList.add(new SessionKeyDerivationMethodMarker.Parser());
        return arrayList;
    }

    static List<Parsable> registeredParsers() {
        return registeredParsers(DataObject.Verifier.Asn1InputStream);
    }
}
