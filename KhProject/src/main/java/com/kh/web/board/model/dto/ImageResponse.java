package com.kh.web.board.model.dto;

import java.util.List;

public class ImageResponse {
	
	private Long boardNo;
	private String boardTitle;
	private String boardContent;
	private List<AttachmentDto> file;
	
	public ImageResponse() {
		super();
	}
	public ImageResponse(Long boardNo, String boardTitle, String boardContent, List<AttachmentDto> file) {
		super();
		this.boardNo = boardNo;
		this.boardTitle = boardTitle;
		this.boardContent = boardContent;
		this.file = file;
	}
	public Long getBoardNo() {
		return boardNo;
	}
	public void setBoardNo(Long boardNo) {
		this.boardNo = boardNo;
	}
	public String getBoardTitle() {
		return boardTitle;
	}
	public void setBoardTitle(String boardTitle) {
		this.boardTitle = boardTitle;
	}
	public String getBoardContent() {
		return boardContent;
	}
	public void setBoardContent(String boardContent) {
		this.boardContent = boardContent;
	}
	public List<AttachmentDto> getFile() {
		return file;
	}
	public void setFile(List<AttachmentDto> file) {
		this.file = file;
	}
	@Override
	public String toString() {
		return "ImageResponse [boardNo=" + boardNo + ", BoardTitle=" + boardTitle + ", BoardContent=" + boardContent
				+ ", file=" + file + "]";
	}
	
	
	
	
}
