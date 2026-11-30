package com.couchbase.lite;

/* JADX INFO: compiled from: ConflictResolver.java */
/* JADX INFO: loaded from: classes3.dex */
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
