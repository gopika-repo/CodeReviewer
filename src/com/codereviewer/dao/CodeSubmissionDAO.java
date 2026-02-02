package com.codereviewer.dao;

import com.codereviewer.dto.CodeSubmission;
import java.util.List;

public interface CodeSubmissionDAO {
    boolean addSubmission(CodeSubmission submission);
    CodeSubmission getSubmissionById(int id);
    List<CodeSubmission> getAllSubmissions();
    boolean updateSubmission(CodeSubmission submission);
    boolean deleteSubmission(int id);
    List<CodeSubmission> getSubmissionsWithErrors();
}
