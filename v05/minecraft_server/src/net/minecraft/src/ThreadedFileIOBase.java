package net.minecraft.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ThreadedFileIOBase implements Runnable {
	public static final ThreadedFileIOBase field_40514_a = new ThreadedFileIOBase();
	private List field_40512_b = Collections.synchronizedList(new ArrayList());
	private volatile long field_40513_c = 0L;
	private volatile long field_40510_d = 0L;
	private volatile boolean field_40511_e = false;

	private ThreadedFileIOBase() {
		Thread var1 = new Thread(this, "File IO Thread");
		var1.setPriority(1);
		var1.start();
	}

	public void run() {
		while(true) {
			this.func_40509_b();
		}
	}

	private void func_40509_b() {
		for(int var1 = 0; var1 < this.field_40512_b.size(); ++var1) {
			IThreadedFileIO var2 = (IThreadedFileIO)this.field_40512_b.get(var1);
			boolean var3 = var2.func_40324_c();
			if(!var3) {
				this.field_40512_b.remove(var1--);
				++this.field_40510_d;
			}

			try {
				if(!this.field_40511_e) {
					Thread.sleep(10L);
				} else {
					Thread.sleep(0L);
				}
			} catch (InterruptedException var6) {
				var6.printStackTrace();
			}
		}

		if(this.field_40512_b.isEmpty()) {
			try {
				Thread.sleep(25L);
			} catch (InterruptedException var5) {
				var5.printStackTrace();
			}
		}

	}

	public void func_40507_a(IThreadedFileIO var1) {
		if(!this.field_40512_b.contains(var1)) {
			++this.field_40513_c;
			this.field_40512_b.add(var1);
		}
	}

	public void func_40508_a() throws InterruptedException {
		this.field_40511_e = true;

		while(this.field_40513_c != this.field_40510_d) {
			Thread.sleep(10L);
		}

		this.field_40511_e = false;
	}
}
