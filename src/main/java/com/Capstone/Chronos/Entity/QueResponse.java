package com.Capstone.Chronos.Entity;


public class QueResponse {

	
	private Executable executable;

	public Executable getExecutable() {
		return executable;
	}

	public void setExecutable(Executable executable) {
		this.executable = executable;
	}
	
	public static class Executable {
        private Integer number;

		public Integer getNumber() {
			return number;
		}

		public void setNumber(Integer number) {
			this.number = number;
		}
        
	}
}
