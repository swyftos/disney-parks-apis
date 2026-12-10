'use strict';
// Locate Couchbase Lite (*.cblite2) databases in the app's private dirs and copy
// them to the app's external files dir (adb-pullable). Reports paths + sizes.
Java.perform(function () {
  try {
    var ActivityThread = Java.use('android.app.ActivityThread');
    var app = ActivityThread.currentApplication();
    var ctx = app.getApplicationContext();
    var filesDir = ctx.getFilesDir().getAbsolutePath();
    var noBackup = ctx.getNoBackupFilesDir().getAbsolutePath();
    var dataDir = ctx.getDataDir().getAbsolutePath();
    var extObj = ctx.getExternalFilesDir(null);
    var extPath = extObj ? extObj.getAbsolutePath() : null;
    send({t:'info', msg:'dataDir='+dataDir+' | files='+filesDir+' | ext='+extPath});

    var File = Java.use('java.io.File');
    var FileInputStream = Java.use('java.io.FileInputStream');
    var FileOutputStream = Java.use('java.io.FileOutputStream');
    var found = [];

    function walk(path, depth){
      if (depth > 7) return;
      var f = File.$new(path);
      var kids = f.listFiles();
      if (kids === null) return;
      for (var i=0;i<kids.length;i++){
        var k = kids[i];
        var kp = k.getAbsolutePath();
        var name = k.getName();
        if (k.isDirectory()){
          if (name.indexOf('.cblite2') >= 0){ found.push(kp); send({t:'db', dir:kp}); }
          walk(kp, depth+1);
        } else {
          if (name.indexOf('.sqlite3')>=0 || name.endsWith('.cblite') || name.endsWith('.db')){
            send({t:'file', path:kp, size:k.length()});
          }
        }
      }
    }
    walk(dataDir, 0);

    function copyFile(srcPath, dstPath){
      var fis = FileInputStream.$new(srcPath);
      var fos = FileOutputStream.$new(dstPath);
      var buf = Java.array('byte', new Array(131072).fill(0));
      var n = fis.read(buf);
      var total = 0;
      while (n > 0){ fos.write(buf, 0, n); total += n; n = fis.read(buf); }
      fis.close(); fos.close();
      return total;
    }

    if (extPath){
      for (var j=0;j<found.length;j++){
        var dbdir = File.$new(found[j]);
        var base = dbdir.getName();
        var outdir = File.$new(extPath + '/cbdump/' + base);
        outdir.mkdirs();
        var files = dbdir.listFiles();
        if (files === null) continue;
        for (var m=0; m<files.length; m++){
          var sf = files[m];
          if (sf.isFile()){
            var nm = sf.getName();
            try {
              var t = copyFile(sf.getAbsolutePath(), extPath+'/cbdump/'+base+'/'+nm);
              send({t:'copied', f:base+'/'+nm, size:t});
            } catch(e){ send({t:'err', f:nm, e:''+e}); }
          }
        }
      }
      send({t:'info', msg:'copied to '+extPath+'/cbdump'});
    } else {
      send({t:'info', msg:'no external files dir'});
    }
    send({t:'done'});
  } catch(e){ send({t:'err', e:''+e, stack:(e.stack||'')}); send({t:'done'}); }
});
