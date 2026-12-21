package com.couchbase.lite;

/* JADX INFO: compiled from: ConflictResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class DefaultConflictResolver implements ConflictResolver {
    DefaultConflictResolver() {
    }

    @Override // com.couchbase.lite.ConflictResolver
    public Document resolve(Conflict conflict) {
        String revisionID;
        String revisionID2;
        Document localDocument = conflict.getLocalDocument();
        Document remoteDocument = conflict.getRemoteDocument();
        if (localDocument == null || remoteDocument == null) {
            return null;
        }
        int iCompareAge = localDocument.compareAge(remoteDocument);
        return (iCompareAge <= 0 && (iCompareAge < 0 || (revisionID = localDocument.getRevisionID()) == null || (revisionID2 = remoteDocument.getRevisionID()) == null || revisionID.compareTo(revisionID2) <= 0)) ? remoteDocument : localDocument;
    }
}
